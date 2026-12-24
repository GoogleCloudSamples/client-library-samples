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

# [START jobs_v4beta1_tenantservice_tenant_create]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4beta1

client = talent_v4beta1.TenantServiceClient()


def create_tenant(project_id: str) -> None:
    """Create a tenant in Cloud Talent Solution.

    Args:
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}"
    tenant = talent_v4beta1.Tenant(
        external_id="tenant123",
        usage_type=talent_v4beta1.Tenant.DataUsageType.ISOLATED,
    )

    try:
        response = client.create_tenant(parent=parent, tenant=tenant)
        print(f"Created tenant: {response.name}")
        print(f"External ID: {response.external_id}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(f"Error: Check that the tenant ID is unique: {e}", file=sys.stderr)
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateTenant request failed for tenant {tenant.external_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4beta1_tenantservice_tenant_create]