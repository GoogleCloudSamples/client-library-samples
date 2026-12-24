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

from environments_airflowcommand_stop import stop_airflow_command

# Support environment variables with optional CLI argument overrides
project_id = os.environ.get("PROJECT_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

location_id = os.environ.get("LOCATION_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if location_id:
    location_id = location_id.strip("'\"")
if not location_id:
    location_id = ""

environment_id = os.environ.get("ENVIRONMENT_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if environment_id:
    environment_id = environment_id.strip("'\"")
if not environment_id:
    environment_id = ""

execution_id = os.environ.get("EXECUTION_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if execution_id:
    execution_id = execution_id.strip("'\"")
if not execution_id:
    execution_id = ""

pod = os.environ.get("POD") or (sys.argv[5] if len(sys.argv) > 5 else None)
if pod:
    pod = pod.strip("'\"")
if not pod:
    pod = ""

pod_namespace = os.environ.get("POD_NAMESPACE") or (sys.argv[6] if len(sys.argv) > 6 else None)
if pod_namespace:
    pod_namespace = pod_namespace.strip("'\"")
if not pod_namespace:
    pod_namespace = ""

force = os.environ.get("FORCE") or (sys.argv[7] if len(sys.argv) > 7 else None)
if force:
    force = force.strip("'\"")
if not force:
    force = ""


if __name__ == "__main__":
    stop_airflow_command(project_id, location_id, environment_id, execution_id, pod, pod_namespace, force)

