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

# [START networkservices_v1_networkservices_servicebinding_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.NetworkServicesClient()


def delete_service_binding(
    project_id: str, location_id: str, service_binding_id: str
) -> None:
    """Deletes a ServiceBinding resource.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud location where the ServiceBinding is
          located (for example, 'global' or 'us-central1').
        service_binding_id: The identifier of the ServiceBinding to delete (for
          example, 'example-service-binding').
    """
    name = f"projects/{project_id}/locations/{location_id}/serviceBindings/{service_binding_id}"

    request = network_services_v1.DeleteServiceBindingRequest(
        name=name,
    )

    try:
        # DeleteServiceBinding is a long-running operation; wait for completion.
        operation = client.delete_service_binding(request=request)
        print("Waiting for operation to complete...")
        operation.result()
        print(f"Service binding deleted: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete service binding {service_binding_id} "
            f"in project {project_id} location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_networkservices_servicebinding_delete]