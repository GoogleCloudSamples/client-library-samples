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

# [START networkservices_v1_networkservices_endpointpolicy_update]
import sys

from google.api_core import exceptions
from google.cloud import network_services_v1
from google.protobuf import field_mask_pb2


def update_endpoint_policy(
    project_id: str, location_id: str, endpoint_policy_id: str
) -> None:
    """Updates an existing EndpointPolicy resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the EndpointPolicy, such as 'global'.
        endpoint_policy_id: The identifier of the EndpointPolicy to update.
    """
    client = network_services_v1.NetworkServicesClient()

    endpoint_policy_name = (
        f"projects/{project_id}/locations/{location_id}/endpointPolicies/{endpoint_policy_id}"
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        endpoint_policy = client.get_endpoint_policy(name=endpoint_policy_name)
        endpoint_policy.description = "Updated endpoint policy description"

        operation = client.update_endpoint_policy(
            endpoint_policy=endpoint_policy,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated endpoint policy: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Update time: {response.update_time}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update endpoint policy {endpoint_policy_id} "
            f"in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_networkservices_endpointpolicy_update]