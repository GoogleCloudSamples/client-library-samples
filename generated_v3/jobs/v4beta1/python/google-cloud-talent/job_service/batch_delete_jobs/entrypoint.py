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

from jobservice_batchdeletejobs import batch_delete_jobs

# Support environment variables with optional CLI argument overrides
project_id = os.environ.get("PROJECT_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

tenant_id = os.environ.get("TENANT_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if tenant_id:
    tenant_id = tenant_id.strip("'\"")
if not tenant_id:
    tenant_id = ""

company_id = os.environ.get("COMPANY_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if company_id:
    company_id = company_id.strip("'\"")
if not company_id:
    company_id = ""

requisition_id = os.environ.get("REQUISITION_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if requisition_id:
    requisition_id = requisition_id.strip("'\"")
if not requisition_id:
    requisition_id = ""


if __name__ == "__main__":
    batch_delete_jobs(project_id, tenant_id, company_id, requisition_id)

