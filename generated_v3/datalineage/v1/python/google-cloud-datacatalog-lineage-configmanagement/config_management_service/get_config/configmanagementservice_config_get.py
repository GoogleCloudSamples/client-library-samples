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

# [START datalineage_v1_configmanagementservice_config_get]
import sys

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_configmanagement_v1

client = datacatalog_lineage_configmanagement_v1.ConfigManagementServiceClient()


def get_config(project_id: str, location_id: str) -> None:
    """Retrieves the lineage configuration for a project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the config, typically 'global'.
    """
    name = f"projects/{project_id}/locations/{location_id}/config"

    request = datacatalog_lineage_configmanagement_v1.GetConfigRequest(
        name=name,
    )

    try:
        response = client.get_config(request=request)
        print(f"Retrieved configuration: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetConfig request failed for {name} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END datalineage_v1_configmanagementservice_config_get]