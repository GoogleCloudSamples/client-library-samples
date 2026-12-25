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

# [START networkservices_v1_networkservices_wasmpluginversions_list]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.NetworkServicesClient()


def list_wasm_plugin_versions(
    project_id: str, wasm_plugin_id: str, location_id: str
) -> None:
    """List WasmPluginVersion resources for a specified WasmPlugin.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        wasm_plugin_id: The ID of the WasmPlugin resource (for example, 'example-wasmplugin-id').
        location_id: The location ID for the WasmPlugin resource (must be 'global').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/wasmPlugins/{wasm_plugin_id}"
    )

    request = network_services_v1.ListWasmPluginVersionsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_wasm_plugin_versions(request=request)
        for wasm_plugin_version in page_result:
            print(f"Version Name: {wasm_plugin_version.name}")
            print(f"Image URI: {wasm_plugin_version.image_uri}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list WasmPluginVersions for project_id={project_id} "
            f"location_id={location_id} wasm_plugin_id={wasm_plugin_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_networkservices_wasmpluginversions_list]