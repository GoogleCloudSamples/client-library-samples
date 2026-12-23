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

# [START retail_v2beta_servingconfigservice_servingconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta
from google.protobuf import field_mask_pb2

client = retail_v2beta.ServingConfigServiceClient()


def update_serving_config(
    project_id: str, location_id: str, catalog_id: str, serving_config_id: str
) -> None:
    """Use the update_serving_config method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location of the Retail Catalog, typically 'global'.
        catalog_id: The Retail catalog ID, such as 'default_catalog'.
        serving_config_id: The ID of the serving config to update.
    """
    serving_config_name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/"
        f"{catalog_id}/servingConfigs/{serving_config_id}"
    )
    serving_config = retail_v2beta.ServingConfig(
        name=serving_config_name,
        display_name="Updated Example Serving Config",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_serving_config(
            serving_config=serving_config,
            update_mask=update_mask,
        )
        print(f"Updated serving config: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateServingConfig request failed for serving config "
            f"{serving_config_id} in project {project_id} and location "
            f"{location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_servingconfigservice_servingconfig_update]