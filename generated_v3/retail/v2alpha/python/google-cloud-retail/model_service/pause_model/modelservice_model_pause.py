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

# [START retail_v2alpha_modelservice_pause_model]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.ModelServiceClient()


def pause_model(location_id: str, catalog_id: str, model_id: str, project_id: str) -> None:
    """Use the pause_model method

    Args:
        location_id: The location ID for the catalog, typically 'global'.
        catalog_id: The Retail catalog ID, typically 'default_catalog'.
        model_id: The ID of the Retail recommendation model to pause.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/models/{model_id}"
    )

    request = retail_v2alpha.PauseModelRequest(name=name)

    try:
        response = client.pause_model(request=request)
        print(f"Model paused: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: PauseModel request failed for model {model_id} in catalog {catalog_id}, "
            f"location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_modelservice_pause_model]