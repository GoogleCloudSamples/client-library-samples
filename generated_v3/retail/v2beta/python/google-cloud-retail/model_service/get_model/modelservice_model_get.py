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

# [START retail_v2beta_modelservice_model_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.ModelServiceClient()


def get_model(
    location_id: str, catalog_id: str, model_id: str, project_id: str
) -> None:
    """Use the get_model method

    Args:
        location_id: The Google Cloud location (region or 'global') where the Retail catalog is hosted.
        catalog_id: The ID of the Retail catalog, typically 'default_catalog'.
        model_id: The ID of the Retail model to retrieve.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/models/{model_id}"
    )

    try:
        response = client.get_model(name=name)
        print(f"Retrieved model: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Model type: {response.type_}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetModel request failed for model {model_id} in project "
            f"{project_id} (location: {location_id}): {e}",
            file=sys.stderr,
        )


# [END retail_v2beta_modelservice_model_get]