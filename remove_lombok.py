import os
import re

def remove_lombok(directory):
    for root, dirs, files in os.walk(directory):
        for file in files:
            if file.endswith('.java'):
                path = os.path.join(root, file)
                with open(path, 'r', encoding='utf-8') as f:
                    content = f.read()

                if 'lombok' in content:
                    lines = content.split('\n')
                    new_lines = []
                    fields = []
                    class_name = ""
                    for line in lines:
                        if line.strip().startswith('import lombok'):
                            continue
                        if line.strip().startswith('@Data') or line.strip().startswith('@Getter') or line.strip().startswith('@Setter') or line.strip().startswith('@Builder') or line.strip().startswith('@NoArgsConstructor') or line.strip().startswith('@AllArgsConstructor') or line.strip().startswith('@RequiredArgsConstructor'):
                            continue
                        new_lines.append(line)
                        
                        match = re.search(r'class\s+(\w+)', line)
                        if match and not class_name:
                            class_name = match.group(1)

                        if class_name and ';' in line and ('private ' in line or 'protected ' in line) and '(' not in line:
                            # It's a field
                            field_match = re.search(r'(private|protected)\s+(?:final\s+)?([\w<>,\s]+?)\s+(\w+)\s*;', line)
                            if field_match:
                                t = field_match.group(2).strip()
                                n = field_match.group(3).strip()
                                is_final = 'final ' in line
                                fields.append((t, n, is_final))

                    # Inject constructors, getters, setters
                    if fields:
                        methods = []
                        
                        # NoArgs Constructor (if not all final)
                        if not all(f[2] for f in fields):
                            methods.append(f"    public {class_name}() {{}}\n")
                        
                        # AllArgs / RequiredArgs Constructor
                        req_fields = [f for f in fields if f[2]] if any(f[2] for f in fields) else fields
                        if req_fields:
                            args = ", ".join([f"{f[0]} {f[1]}" for f in req_fields])
                            assignments = "\n".join([f"        this.{f[1]} = {f[1]};" for f in req_fields])
                            methods.append(f"    public {class_name}({args}) {{\n{assignments}\n    }}\n")
                        
                        # Builder (Simple)
                        if any('Builder' in c for c in content.split('\n')):
                            methods.append(f"    public static {class_name}Builder builder() {{ return new {class_name}Builder(); }}\n")
                            methods.append(f"    public static class {class_name}Builder {{\n")
                            for f in fields:
                                methods.append(f"        private {f[0]} {f[1]};\n")
                            for f in fields:
                                methods.append(f"        public {class_name}Builder {f[1]}({f[0]} {f[1]}) {{ this.{f[1]} = {f[1]}; return this; }}\n")
                            
                            b_args = ", ".join([f"this.{f[1]}" for f in fields])
                            if not all(f[2] for f in fields):
                                methods.append(f"        public {class_name} build() {{ {class_name} c = new {class_name}(); ")
                                for f in fields:
                                    methods.append(f" c.set{f[1][0].upper() + f[1][1:]}(this.{f[1]});")
                                methods.append(" return c; }\n    }\n")
                            else:
                                methods.append(f"        public {class_name} build() {{ return new {class_name}({b_args}); }}\n    }}\n")

                        # Getters and Setters
                        for f in fields:
                            t = f[0]
                            n = f[1]
                            cap_n = n[0].upper() + n[1:]
                            get_prefix = "is" if t.lower() == "boolean" else "get"
                            methods.append(f"    public {t} {get_prefix}{cap_n}() {{ return this.{n}; }}\n")
                            if not f[2]: # not final
                                methods.append(f"    public void set{cap_n}({t} {n}) {{ this.{n} = {n}; }}\n")
                        
                        # Insert before last brace
                        for i in range(len(new_lines)-1, -1, -1):
                            if '}' in new_lines[i]:
                                new_lines.insert(i, "\n".join(methods))
                                break
                    
                    with open(path, 'w', encoding='utf-8') as f:
                        f.write("\n".join(new_lines))

remove_lombok('c:/Users/USER/Desktop/Printopia-API/src')
