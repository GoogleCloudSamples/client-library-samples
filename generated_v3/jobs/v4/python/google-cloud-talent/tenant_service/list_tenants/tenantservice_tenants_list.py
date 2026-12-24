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

# [START jobs_v4_tenantservice_tenants_list]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.TenantServiceClient()


def list_tenants(project_id: str) -> None:
    """List tenants in a Google Cloud project.

    Args:
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}"

    request = talent_v4.ListTenantsRequest(
        parent=parent,
    )

    try:
        response = client.list_tenants(request=request)
        for tenant in response:
            print(f"Tenant name: {tenant.name}")
            print(f"External ID: {tenant.external_id}")
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            f"Error: Verify that the caller has sufficient permissions: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListTenants request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_tenantservice_tenants_list]