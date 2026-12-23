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

# [START networkservices_v1_networkservices_wasmpluginversion_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.NetworkServicesClient()


def delete_wasm_plugin_version(
    project_id: str,
    wasm_plugin_id: str,
    location_id: str,
    wasm_plugin_version_id: str,
) -> None:
    """Deletes a WasmPluginVersion resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        wasm_plugin_id: The identifier of the parent WasmPlugin (for example, 'example-wasmplugin-id').
        location_id: The Google Cloud location ID. For WasmPlugin resources, this is 'global'.
        wasm_plugin_version_id: The identifier of the WasmPluginVersion to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"wasmPlugins/{wasm_plugin_id}/versions/{wasm_plugin_version_id}"
    )

    try:
        operation = client.delete_wasm_plugin_version(name=name)
        operation.result()
        print(f"Deleted WasmPluginVersion: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete WasmPluginVersion {wasm_plugin_version_id} "
            f"in WasmPlugin {wasm_plugin_id} (project_id={project_id}, "
            f"location_id={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_networkservices_wasmpluginversion_delete]