# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

import os
import sys

from metastoreservice_table_rename import rename_table

# Support environment variables with optional CLI argument overrides
location_id = os.environ.get("LOCATION_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if location_id:
    location_id = location_id.strip("'\"")
if not location_id:
    location_id = ""

catalog_id = os.environ.get("CATALOG_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if catalog_id:
    catalog_id = catalog_id.strip("'\"")
if not catalog_id:
    catalog_id = ""

database_id = os.environ.get("DATABASE_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if database_id:
    database_id = database_id.strip("'\"")
if not database_id:
    database_id = ""

table_id = os.environ.get("TABLE_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if table_id:
    table_id = table_id.strip("'\"")
if not table_id:
    table_id = ""

new_table_id = os.environ.get("NEW_TABLE_ID") or (sys.argv[5] if len(sys.argv) > 5 else None)
if new_table_id:
    new_table_id = new_table_id.strip("'\"")
if not new_table_id:
    new_table_id = ""

project_id = os.environ.get("PROJECT_ID") or (sys.argv[6] if len(sys.argv) > 6 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""


if __name__ == "__main__":
    rename_table(location_id, catalog_id, database_id, table_id, new_table_id, project_id)

