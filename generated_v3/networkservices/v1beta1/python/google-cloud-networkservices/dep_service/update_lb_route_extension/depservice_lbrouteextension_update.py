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

# [START networkservices_v1beta1_depservice_lbrouteextension_update]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1beta1
from google.protobuf import field_mask_pb2

client = network_services_v1beta1.DepServiceClient()


def update_lb_route_extension(
    project_id: str, location_id: str, lb_route_extension_id: str
) -> None:
    """Update the description of an existing LbRouteExtension resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region or 'global') where the LbRouteExtension is located.
        lb_route_extension_id: The ID of the LbRouteExtension resource to update.
    """
    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    lb_route_extension = network_services_v1beta1.LbRouteExtension(
        name=f"projects/{project_id}/locations/{location_id}/lbRouteExtensions/{lb_route_extension_id}",
        description="Updated description for the route extension.",
    )

    try:
        operation = client.update_lb_route_extension(
            lb_route_extension=lb_route_extension,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated LbRouteExtension: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update LbRouteExtension {lb_route_extension_id} "
            f"in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1beta1_depservice_lbrouteextension_update]