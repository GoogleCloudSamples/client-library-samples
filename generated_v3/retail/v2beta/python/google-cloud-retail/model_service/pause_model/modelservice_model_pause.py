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

# [START retail_v2beta_modelservice_pause_model]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.ModelServiceClient()


def pause_model(
    location_id: str, catalog_id: str, model_id: str, project_id: str
) -> None:
    """Pause training and serving for a specified model.

    Args:
        location_id: The Google Cloud region or 'global' for the Retail catalog and model.
        catalog_id: The ID of the Retail catalog, typically 'default_catalog'.
        model_id: The server-generated or caller-assigned ID of the model to pause.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/catalogs/{catalog_id}/models/{model_id}"
    )

    try:
        response = client.pause_model(name=name)
        print(f"Model paused: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Verify that the target model exists and that the identifiers are correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: PauseModel failed for model {model_id} in project {project_id} (location: {location_id}): {exc}",
            file=sys.stderr,
        )
# [END retail_v2beta_modelservice_pause_model]