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

from dataplexservice_task_create import create_task

# Support environment variables with optional CLI argument overrides
location_id = os.environ.get("LOCATION_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if location_id:
    location_id = location_id.strip("'\"")
if not location_id:
    location_id = ""

lake_id = os.environ.get("LAKE_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if lake_id:
    lake_id = lake_id.strip("'\"")
if not lake_id:
    lake_id = ""

task_id = os.environ.get("TASK_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if task_id:
    task_id = task_id.strip("'\"")
if not task_id:
    task_id = ""

project_id = os.environ.get("PROJECT_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

service_account = os.environ.get("SERVICE_ACCOUNT") or (sys.argv[5] if len(sys.argv) > 5 else None)
if service_account:
    service_account = service_account.strip("'\"")
if not service_account:
    service_account = ""


if __name__ == "__main__":
    create_task(location_id, lake_id, task_id, project_id, service_account)

