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

# [START networkservices_v1beta1_depservice_extensionbinding_get]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1beta1


def get_extension_binding(
    project_id: str, location_id: str, extension_binding_id: str
) -> None:
    """Retrieve an existing ExtensionBinding resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the
            ExtensionBinding is located (for example, 'global' or 'us-central1').
        extension_binding_id: The identifier of the ExtensionBinding resource to
            retrieve.
    """
    client = network_services_v1beta1.DepServiceClient()
    name = (
        f"projects/{project_id}/locations/{location_id}/extensionBindings/"
        f"{extension_binding_id}"
    )

    request = network_services_v1beta1.GetExtensionBindingRequest(
        name=name,
    )

    try:
        response = client.get_extension_binding(request=request)
        print(f"Name: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Producer extension: {response.producer_extension}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve ExtensionBinding {extension_binding_id} "
            f"in project={project_id} location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1beta1_depservice_extensionbinding_get]