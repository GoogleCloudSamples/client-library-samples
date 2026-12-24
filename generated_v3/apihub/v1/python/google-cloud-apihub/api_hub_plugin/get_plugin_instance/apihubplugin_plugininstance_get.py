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

# [START apihub_v1_apihubplugin_plugininstance_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubPluginClient(transport="rest")


def get_plugin_instance(
    project_id: str, location_id: str, plugin_id: str, instance_id: str
) -> None:
    """Retrieves a plugin instance from API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the API Hub instance is located (for example, 'us-central1').
        plugin_id: The ID of the plugin (for example, 'example-plugin-id').
        instance_id: The ID of the plugin instance to retrieve (for example, 'example-instance-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/plugins/{plugin_id}/instances/{instance_id}"

    try:
        response = client.get_plugin_instance(name=name)
        print(f"Plugin instance retrieved: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: get_plugin_instance failed for project_id={project_id} "
            f"location_id={location_id} plugin_id={plugin_id} instance_id={instance_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_apihubplugin_plugininstance_get]