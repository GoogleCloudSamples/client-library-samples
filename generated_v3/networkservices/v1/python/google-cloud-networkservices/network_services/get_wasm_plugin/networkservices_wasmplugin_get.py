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

# [START networkservices_v1_networkservices_wasmplugin_get]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.NetworkServicesClient()


def get_wasm_plugin(project_id: str, wasm_plugin_id: str, location_id: str) -> None:
    """Retrieves an existing WasmPlugin resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        wasm_plugin_id: The caller-chosen ID of the WasmPlugin to retrieve (for example, 'example-wasmplugin-id').
        location_id: The Google Cloud location (for example, 'global').
    """
    name = f"projects/{project_id}/locations/{location_id}/wasmPlugins/{wasm_plugin_id}"

    request = network_services_v1.GetWasmPluginRequest(
        name=name,
    )

    try:
        response = client.get_wasm_plugin(request=request)
        print(f"Retrieved WasmPlugin: {response.name}")
        print(f"Description: {response.description}")
        print(f"Main version ID: {response.main_version_id}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve WasmPlugin {wasm_plugin_id} in project {project_id}, location {location_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_networkservices_wasmplugin_get]