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

# [START networkservices_v1beta1_depservice_extensionbinding_update]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1beta1
from google.protobuf import field_mask_pb2

client = network_services_v1beta1.DepServiceClient()


def update_extension_binding(
    project_id: str, location_id: str, extension_binding_id: str
) -> None:
    """Updates an existing extension binding.

    Args:
        project_id: The ID of the Google Cloud project.
        location_id: The location of the extension binding resource, or 'global'.
        extension_binding_id: The ID of the extension binding to update.
    """
    extension_binding = network_services_v1beta1.ExtensionBinding(
        name=f"projects/{project_id}/locations/{location_id}/extensionBindings/{extension_binding_id}",
        description="Updated description for the extension binding",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    request = network_services_v1beta1.UpdateExtensionBindingRequest(
        extension_binding=extension_binding,
        update_mask=update_mask,
    )

    try:
        operation = client.update_extension_binding(request=request)
        print(f"Waiting for operation {operation.operation.name} to complete...")

        response = operation.result()
        print(f"Updated extension binding: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update extension binding '{extension_binding_id}' in '{project_id}/{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1beta1_depservice_extensionbinding_update]