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

# [START saasservicemgmt_v1beta1_saasdeployments_tenants_list]
import sys

import google.api_core.exceptions
from google.cloud import saasplatform_saasservicemgmt_v1beta1

client = saasplatform_saasservicemgmt_v1beta1.SaasDeploymentsClient()


def list_tenants(project_id: str, location_id: str) -> None:
    """Lists SaaS deployment tenants in a Google Cloud project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us-central1' or 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    request = saasplatform_saasservicemgmt_v1beta1.ListTenantsRequest(parent=parent)

    try:
        response = client.list_tenants(request=request)
        for tenant in response:
            print(f"Tenant name: {tenant.name}")
            if getattr(tenant, "create_time", None):
                print(f"Creation date: {tenant.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list tenants (project_id={project_id}, location_id={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END saasservicemgmt_v1beta1_saasdeployments_tenants_list]