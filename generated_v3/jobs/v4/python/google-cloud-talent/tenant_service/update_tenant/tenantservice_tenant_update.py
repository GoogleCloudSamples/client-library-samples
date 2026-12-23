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

# [START jobs_v4_tenantservice_tenant_update]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4
from google.protobuf import field_mask_pb2

client = talent_v4.TenantServiceClient()


def update_tenant(project_id: str, tenant_id: str) -> None:
    """Use the update_tenant method

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The server-generated ID of the tenant to update.
    """
    tenant = talent_v4.Tenant(
        name=f"projects/{project_id}/tenants/{tenant_id}",
        external_id="updated-example-external-id",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["external_id"])

    try:
        response = client.update_tenant(tenant=tenant, update_mask=update_mask)
        print(f"Updated tenant: {response.name}")
        print(f"Updated external ID: {response.external_id}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: UpdateTenant request failed for tenant {tenant_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_tenantservice_tenant_update]