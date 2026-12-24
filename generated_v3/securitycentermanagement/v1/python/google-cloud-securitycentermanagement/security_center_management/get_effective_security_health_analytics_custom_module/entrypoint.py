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

from securitycentermanagement_effectivesecurityhealthanalyticscustommodule_get import get_effective_security_health_analytics_custom_module

# Support environment variables with optional CLI argument overrides
location_id = os.environ.get("LOCATION_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if location_id:
    location_id = location_id.strip("'\"")
if not location_id:
    location_id = ""

project_id = os.environ.get("PROJECT_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

effective_security_health_analytics_custom_module_id = os.environ.get("EFFECTIVE_SECURITY_HEALTH_ANALYTICS_CUSTOM_MODULE_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if effective_security_health_analytics_custom_module_id:
    effective_security_health_analytics_custom_module_id = effective_security_health_analytics_custom_module_id.strip("'\"")
if not effective_security_health_analytics_custom_module_id:
    effective_security_health_analytics_custom_module_id = ""


if __name__ == "__main__":
    get_effective_security_health_analytics_custom_module(location_id, project_id, effective_security_health_analytics_custom_module_id)

