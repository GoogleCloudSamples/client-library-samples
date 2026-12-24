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

# [START retail_v2beta_servingconfigservice_servingconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.ServingConfigServiceClient()


def get_serving_config(
    location_id: str, catalog_id: str, serving_config_id: str, project_id: str
) -> None:
    """Retrieves a serving configuration from the Retail catalog.

    Args:
        location_id: The Google Cloud location (for example, 'global').
        catalog_id: The ID of the Retail catalog (for example, 'default_catalog').
        serving_config_id: The ID of the ServingConfig (for example, 'default_search').
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/"
        f"servingConfigs/{serving_config_id}"
    )

    request = retail_v2beta.GetServingConfigRequest(name=name)

    try:
        response = client.get_serving_config(request=request)
        print(f"Retrieved serving config: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetServingConfig request failed for serving config {serving_config_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_servingconfigservice_servingconfig_get]