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

# [START jobs_v4_tenantservice_tenant_delete]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.TenantServiceClient()


def delete_tenant(project_id: str, tenant_id: str) -> None:
    """Deletes an existing tenant.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The server-generated ID of the tenant, retrieved from an existing tenant resource.
    """
    name = client.tenant_path(project_id, tenant_id)

    try:
        client.delete_tenant(name=name)
        print(f"Deleted tenant: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the tenant exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteTenant request failed for tenant {tenant_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_tenantservice_tenant_delete]