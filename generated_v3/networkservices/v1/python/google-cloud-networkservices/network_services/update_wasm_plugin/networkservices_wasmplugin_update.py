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

# [START networkservices_v1_networkservices_wasmplugin_update]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1
from google.protobuf import field_mask_pb2

client = network_services_v1.NetworkServicesClient()


def update_wasm_plugin(
    project_id: str, location_id: str, wasm_plugin_id: str
) -> None:
    """Updates the description of an existing WasmPlugin resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID (must be 'global' for WasmPlugin resources).
        wasm_plugin_id: The identifier of the WasmPlugin to update.
    """
    wasm_plugin = network_services_v1.WasmPlugin(
        name=f"projects/{project_id}/locations/{location_id}/wasmPlugins/{wasm_plugin_id}",
        description="Updated description for example WasmPlugin",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_wasm_plugin(
            wasm_plugin=wasm_plugin,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Main Version ID: {response.main_version_id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update WasmPlugin {wasm_plugin_id} "
            f"in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_networkservices_wasmplugin_update]