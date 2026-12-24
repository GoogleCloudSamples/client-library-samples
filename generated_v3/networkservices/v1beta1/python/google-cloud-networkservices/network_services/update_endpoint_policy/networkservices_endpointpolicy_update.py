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

# [START networkservices_v1beta1_networkservices_endpointpolicy_update]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1beta1
from google.protobuf import field_mask_pb2


def update_endpoint_policy(
    project_id: str, location_id: str, endpoint_policy_id: str
) -> None:
    """Updates an endpoint policy in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the endpoint policy. The service requires this to be 'global'.
        endpoint_policy_id: The ID of the endpoint policy to update.
    """
    client = network_services_v1beta1.NetworkServicesClient()

    policy_name = (
        f"projects/{project_id}/locations/{location_id}/endpointPolicies/{endpoint_policy_id}"
    )

    endpoint_matcher = network_services_v1beta1.EndpointMatcher(
        metadata_label_matcher=network_services_v1beta1.EndpointMatcher.MetadataLabelMatcher(
            metadata_label_match_criteria=network_services_v1beta1.EndpointMatcher.MetadataLabelMatcher.MetadataLabelMatchCriteria.MATCH_ALL,
            metadata_labels=[
                network_services_v1beta1.EndpointMatcher.MetadataLabelMatcher.MetadataLabels(
                    label_name="env",
                    label_value="prod",
                )
            ],
        )
    )

    endpoint_policy = network_services_v1beta1.EndpointPolicy(
        name=policy_name,
        description="Updated endpoint policy description",
        type_=network_services_v1beta1.EndpointPolicy.EndpointPolicyType.SIDECAR_PROXY,
        endpoint_matcher=endpoint_matcher,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_endpoint_policy(
            endpoint_policy=endpoint_policy,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated endpoint policy: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateEndpointPolicy request failed for endpoint policy "
            f"{endpoint_policy_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networkservices_v1beta1_networkservices_endpointpolicy_update]