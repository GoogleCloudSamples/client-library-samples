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

# [START discoveryengine_v1alpha_recommendationservice_recommend]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha


def recommend(
    project_id: str,
    collection_id: str,
    location_id: str,
    engine_id: str,
    serving_config_id: str,
) -> None:
    """Generates recommendations for a user event.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        collection_id: ID of the collection (for example, 'default_collection').
        location_id: The Google Cloud location ID (must be 'global' for RecommendationService).
        engine_id: ID of the engine (for example, 'example-engine-id').
        serving_config_id: ID of the serving configuration (for example, 'default_serving_config').
    """
    client_options = (
        {"api_endpoint": f"{location_id}-discoveryengine.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1alpha.RecommendationServiceClient(
        client_options=client_options
    )

    serving_config = (
        f"projects/{project_id}/locations/{location_id}/collections/{collection_id}/"
        f"engines/{engine_id}/servingConfigs/{serving_config_id}"
    )
    user_event = discoveryengine_v1alpha.UserEvent(
        event_type="view-home-page",
        user_pseudo_id="example-user-pseudo-id",
    )

    # Set validate_only=True to test integration without a trained model.
    request = discoveryengine_v1alpha.RecommendRequest(
        serving_config=serving_config,
        user_event=user_event,
        validate_only=True,
    )

    try:
        response = client.recommend(request=request)
        for result in response.results:
            print(f"Recommended document ID: {result.id}")
        print(f"Attribution token: {response.attribution_token}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: recommendation failed for project_id={project_id} "
            f"location_id={location_id} collection_id={collection_id} "
            f"engine_id={engine_id} serving_config_id={serving_config_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_recommendationservice_recommend]