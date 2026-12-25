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

# [START apihub_v1_apihubplugin_disable_plugin]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubPluginClient(transport="rest")


def disable_plugin(project_id: str, location_id: str, plugin_id: str) -> None:
    """Disables an API Hub plugin.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        plugin_id: ID of the Plugin (for example, 'example-plugin-id')
    """
    name = f"projects/{project_id}/locations/{location_id}/plugins/{plugin_id}"

    request = apihub_v1.DisablePluginRequest(name=name)

    try:
        response = client.disable_plugin(request=request)
        print(f"Disabled plugin: {response.name}")
        print(f"Plugin state: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: disable_plugin failed for project_id={project_id}, "
            f"location_id={location_id}, plugin_id={plugin_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubplugin_disable_plugin]