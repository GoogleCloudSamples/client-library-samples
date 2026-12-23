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

# [START apihub_v1_apihubplugin_plugininstance_update]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1
from google.protobuf import field_mask_pb2

client = apihub_v1.ApiHubPluginClient(transport="rest")


def update_plugin_instance(
    project_id: str, location_id: str, plugin_id: str, plugin_instance_id: str
) -> None:
    """Updates the display name of an API Hub plugin instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location.
        plugin_id: The ID of the parent API Hub plugin.
        plugin_instance_id: The ID of the plugin instance to update.
    """
    instance_name = (
        f"projects/{project_id}/locations/{location_id}/plugins/{plugin_id}"
        f"/instances/{plugin_instance_id}"
    )

    plugin_instance = apihub_v1.PluginInstance(
        name=instance_name,
        display_name="Updated Plugin Instance",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_plugin_instance(
            plugin_instance=plugin_instance,
            update_mask=update_mask,
        )
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"State: {response.state.name}")
        print(f"Update Time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update plugin instance "
            f"(project_id={project_id}, location_id={location_id}, "
            f"plugin_id={plugin_id}, plugin_instance_id={plugin_instance_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubplugin_plugininstance_update]