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

# [START networksecurity_v1alpha1_intercept_interceptendpointgroupassociation_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.InterceptClient()


def get_intercept_endpoint_group_association(
    project_id: str,
    location_id: str,
    intercept_endpoint_group_association_id: str,
) -> None:
    """Use the get_intercept_endpoint_group_association method

    Args:
        project_id: The Google Cloud project ID hosting the endpoint group association.
        location_id: The Google Cloud location where the InterceptEndpointGroupAssociation is deployed. Typically 'global'.
        intercept_endpoint_group_association_id: The ID of the InterceptEndpointGroupAssociation. May be caller-specified or server-generated upon resource creation; retrieve from an existing association or List response.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"interceptEndpointGroupAssociations/{intercept_endpoint_group_association_id}"
    )

    request = network_security_v1alpha1.GetInterceptEndpointGroupAssociationRequest(
        name=name,
    )

    try:
        response = client.get_intercept_endpoint_group_association(request=request)
        print(f"Resource name: {response.name}")
        print(f"Intercept endpoint group: {response.intercept_endpoint_group}")
        print(f"Network: {response.network}")
        print(f"State: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve association "
            f"(project_id={project_id}, location_id={location_id}, "
            f"intercept_endpoint_group_association_id={intercept_endpoint_group_association_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_intercept_interceptendpointgroupassociation_get]