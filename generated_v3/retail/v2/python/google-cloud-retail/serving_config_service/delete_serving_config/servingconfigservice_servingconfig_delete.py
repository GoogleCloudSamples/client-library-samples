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

# [START retail_v2_servingconfigservice_servingconfig_delete]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2

client = retail_v2.ServingConfigServiceClient()


def delete_serving_config(
    location_id: str, catalog_id: str, serving_config_id: str, project_id: str
) -> None:
    """Deletes a serving config from the specified Retail catalog.

    Args:
        location_id: The Google Cloud location where the catalog and serving
          config are hosted (typically 'global').
        catalog_id: The ID of the Retail catalog (typically 'default_catalog').
        serving_config_id: The ID of the ServingConfig to delete.
        project_id: The Google Cloud project ID or project number.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/"
        f"{catalog_id}/servingConfigs/{serving_config_id}"
    )

    try:
        client.delete_serving_config(name=name)
        print(f"Deleted serving config: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteServingConfig request failed for serving config "
            f"{serving_config_id} in project {project_id} and location "
            f"{location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2_servingconfigservice_servingconfig_delete]