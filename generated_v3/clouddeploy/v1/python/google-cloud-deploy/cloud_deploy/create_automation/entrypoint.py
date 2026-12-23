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

from clouddeploy_automation_create import create_automation

# Support environment variables with optional CLI argument overrides
project_id = os.environ.get("PROJECT_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

automation_id = os.environ.get("AUTOMATION_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if automation_id:
    automation_id = automation_id.strip("'\"")
if not automation_id:
    automation_id = ""

service_account = os.environ.get("SERVICE_ACCOUNT") or (sys.argv[3] if len(sys.argv) > 3 else None)
if service_account:
    service_account = service_account.strip("'\"")
if not service_account:
    service_account = ""

location_id = os.environ.get("LOCATION_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if location_id:
    location_id = location_id.strip("'\"")
if not location_id:
    location_id = ""

delivery_pipeline_id = os.environ.get("DELIVERY_PIPELINE_ID") or (sys.argv[5] if len(sys.argv) > 5 else None)
if delivery_pipeline_id:
    delivery_pipeline_id = delivery_pipeline_id.strip("'\"")
if not delivery_pipeline_id:
    delivery_pipeline_id = ""


if __name__ == "__main__":
    create_automation(project_id, automation_id, service_account, location_id, delivery_pipeline_id)

