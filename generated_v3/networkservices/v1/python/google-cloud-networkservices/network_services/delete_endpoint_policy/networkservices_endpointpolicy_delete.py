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

# [START networkservices_v1_networkservices_endpointpolicy_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.NetworkServicesClient()


def delete_endpoint_policy(
    project_id: str, location_id: str, endpoint_policy_id: str
) -> None:
    """Use the delete_endpoint_policy method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the endpoint policy resides,
          such as 'global' or a supported region.
        endpoint_policy_id: The caller-specified identifier of the
          EndpointPolicy to delete, created in a prior operation.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"endpointPolicies/{endpoint_policy_id}"
    )

    try:
        operation = client.delete_endpoint_policy(name=name)
        operation.result()
        print(f"Deleted endpoint policy: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteEndpointPolicy request failed for endpoint policy "
            f"{endpoint_policy_id} in project {project_id} and location "
            f"{location_id}: {e}",
            file=sys.stderr,
        )
# [END networkservices_v1_networkservices_endpointpolicy_delete]