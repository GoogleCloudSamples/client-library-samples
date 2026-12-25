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

# [START retail_v2_modelservice_model_update]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2
from google.protobuf import field_mask_pb2

client = retail_v2.ModelServiceClient()


def update_model(
    project_id: str, location_id: str, catalog_id: str, model_id: str
) -> None:
    """Use the update_model method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location. Retail API models typically use
          'global'.
        catalog_id: The Retail catalog ID, typically 'default_catalog'.
        model_id: The ID of the Retail model to update.
    """
    model_name = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/models/{model_id}"
    model = retail_v2.Model(
        name=model_name,
        periodic_tuning_state=retail_v2.Model.PeriodicTuningState.PERIODIC_TUNING_DISABLED,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["periodic_tuning_state"])

    try:
        response = client.update_model(model=model, update_mask=update_mask)
        print(f"Updated model: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: UpdateModel request failed for model {model_id} in catalog {catalog_id}, location {location_id}, project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2_modelservice_model_update]