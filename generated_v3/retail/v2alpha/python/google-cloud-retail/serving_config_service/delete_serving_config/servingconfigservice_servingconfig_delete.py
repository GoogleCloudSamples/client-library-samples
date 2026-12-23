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

# [START retail_v2alpha_servingconfigservice_servingconfig_delete]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.ServingConfigServiceClient()


def delete_serving_config(
    location_id: str, catalog_id: str, serving_config_id: str, project_id: str
) -> None:
    """Delete a serving configuration from a catalog.

    Args:
        location_id: The Google Cloud location where the catalog is located
          (for example, 'global').
        catalog_id: The ID of the Retail catalog, typically 'default_catalog'.
        serving_config_id: The ID of the serving config to delete.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
        f"/servingConfigs/{serving_config_id}"
    )

    try:
        client.delete_serving_config(name=name)
        print(f"Deleted serving config: {name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            "Error: Verify that the serving config exists and the ID is"
            f" correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: DeleteServingConfig request failed for serving config"
            f" {serving_config_id} in catalog {catalog_id}, location"
            f" {location_id}, project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2alpha_servingconfigservice_servingconfig_delete]