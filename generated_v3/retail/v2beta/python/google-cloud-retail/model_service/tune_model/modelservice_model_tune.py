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

# [START retail_v2beta_modelservice_tune_model]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta


def tune_model(
    location_id: str, catalog_id: str, model_id: str, project_id: str
) -> None:
    """Tunes an existing Retail model.

    Args:
        location_id: The Google Cloud region for the Retail catalog.
        catalog_id: The Retail catalog ID containing the model.
        model_id: The Retail model ID to tune.
        project_id: The Google Cloud project ID hosting the catalog and model.
    """
    client = retail_v2beta.ModelServiceClient()

    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/catalogs/{catalog_id}/models/{model_id}"
    )

    try:
        model = client.get_model(name=name)
        model_type = getattr(model, "type_", "") or getattr(model, "type", "")
        if model_type == "recently-viewed":
            print(
                f"Model '{model_id}' has type '{model_type}', which does not support manual tuning."
            )
        else:
            request = retail_v2beta.TuneModelRequest(name=name)
            operation = client.tune_model(request=request)
            print(f"Tune model operation started: {operation.operation.name}")
            response = operation.result()
            print(f"Model tuning completed successfully: {response}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the model exists and the resource path is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.InvalidArgument as exc:
        print(
            f"Error: Check that the model type supports manual tuning and the request parameters are valid: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as exc:
        print(
            f"Error: Check that the model meets tuning prerequisites and training data requirements: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: TuneModel request failed for model {model_id} "
            f"in project {project_id} (location {location_id}): {exc}",
            file=sys.stderr,
        )
# [END retail_v2beta_modelservice_tune_model]