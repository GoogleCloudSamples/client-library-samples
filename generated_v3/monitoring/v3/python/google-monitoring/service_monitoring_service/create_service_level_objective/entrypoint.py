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

from servicemonitoringservice_servicelevelobjective_create import create_service_level_objective

# Support environment variables with optional CLI argument overrides
service_id = os.environ.get("SERVICE_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if service_id:
    service_id = service_id.strip("'\"")
if not service_id:
    service_id = ""

service_level_objective_id = os.environ.get("SERVICE_LEVEL_OBJECTIVE_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if service_level_objective_id:
    service_level_objective_id = service_level_objective_id.strip("'\"")
if not service_level_objective_id:
    service_level_objective_id = ""

project_id = os.environ.get("PROJECT_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""


if __name__ == "__main__":
    create_service_level_objective(service_id, service_level_objective_id, project_id)

