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

# [START apihub_v1_apihubplugin_plugin_create]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1


def create_plugin(project_id: str, location_id: str, plugin_id: str) -> None:
    """Create a plugin in Google Cloud API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        plugin_id: The ID to use for the Plugin resource.
    """
    client = apihub_v1.ApiHubPluginClient(transport="rest")

    parent = f"projects/{project_id}/locations/{location_id}"
    plugin = apihub_v1.Plugin(
        display_name="Example Plugin",
        description="Plugin created in API Hub.",
        plugin_category=apihub_v1.PluginCategory.API_GATEWAY,
        actions_config=[
            apihub_v1.PluginActionConfig(
                id="example-action-id",
                display_name="Example Action",
                description="Example action configuration for the plugin.",
                trigger_mode=apihub_v1.PluginActionConfig.TriggerMode.API_HUB_ON_DEMAND_TRIGGER,
            )
        ],
    )

    try:
        response = client.create_plugin(
            parent=parent,
            plugin=plugin,
            plugin_id=plugin_id,
        )
        print(f"Created plugin: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Display Name: {response.display_name}")
        print(f"Plugin Category: {response.plugin_category.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create plugin {plugin_id} in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubplugin_plugin_create]