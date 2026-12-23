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

# [START apihub_v1_apihubplugin_plugininstances_list]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubPluginClient(transport="rest")


def list_plugin_instances(project_id: str, location_id: str, plugin_id: str) -> None:
    """Use the list_plugin_instances method

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        plugin_id: ID of the Plugin (for example, 'example-plugin-id')
    """
    parent = f"projects/{project_id}/locations/{location_id}/plugins/{plugin_id}"

    request = apihub_v1.ListPluginInstancesRequest(
        parent=parent,
    )

    try:
        page_result = client.list_plugin_instances(request=request)
        for plugin_instance in page_result:
            print(f"Plugin instance name: {plugin_instance.name}")
            print(f"Plugin instance state: {plugin_instance.state}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list plugin instances for project_id={project_id} "
            f"location_id={location_id} plugin_id={plugin_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubplugin_plugininstances_list]