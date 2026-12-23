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

# [START networkservices_v1beta1_networkservices_endpointpolicy_get]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1beta1

client = network_services_v1beta1.NetworkServicesClient()


def get_endpoint_policy(
    project_id: str, endpoint_policy_id: str, location_id: str
) -> None:
    """Retrieves an EndpointPolicy resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        endpoint_policy_id: User-defined identifier of the EndpointPolicy to retrieve.
        location_id: The Google Cloud location ID (must be 'global' for EndpointPolicy).
    """
    name = f"projects/{project_id}/locations/{location_id}/endpointPolicies/{endpoint_policy_id}"

    try:
        response = client.get_endpoint_policy(name=name)
        print(f"Retrieved endpoint policy: {response.name}")
        print(f"Endpoint policy type: {response.type_}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to retrieve endpoint policy {endpoint_policy_id} "
            f"in project {project_id} location {location_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1beta1_networkservices_endpointpolicy_get]