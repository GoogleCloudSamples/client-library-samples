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

# [START discoveryengine_v1beta_recommendationservice_recommend]
import sys
import uuid

import google.api_core.client_options
import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta


def recommend(
    project_id: str,
    collection_id: str,
    location_id: str,
    engine_id: str,
    serving_config_id: str,
) -> None:
    """Fetches recommendations using RecommendationService.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        collection_id: The collection ID (for example, 'default_collection').
        location_id: The geographic location of the Discovery Engine resources (for example, 'global').
        engine_id: The engine ID (for example, 'example-recommendation-engine').
        serving_config_id: The serving config ID (for example, 'default_recommendation').
    """
    client_options = (
        google.api_core.client_options.ClientOptions(
            api_endpoint=f"{location_id}-discoveryengine.googleapis.com"
        )
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1beta.RecommendationServiceClient(
        client_options=client_options
    )

    serving_config = (
        f"projects/{project_id}/locations/{location_id}/collections/{collection_id}/"
        f"engines/{engine_id}/servingConfigs/{serving_config_id}"
    )
    user_event = discoveryengine_v1beta.UserEvent(
        event_type="view-home-page",
        user_pseudo_id=str(uuid.uuid4()),
    )

    request = discoveryengine_v1beta.RecommendRequest(
        serving_config=serving_config,
        user_event=user_event,
        page_size=5,
        validate_only=True,
    )

    try:
        response = client.recommend(request=request)
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to get recommendations for project_id={project_id} "
            f"location_id={location_id} engine_id={engine_id} "
            f"serving_config_id={serving_config_id}: {exc.message}",
            file=sys.stderr,
        )
        raise

    for result in response.results:
        print(f"Recommended document ID: {result.id}")
    print(f"Attribution token: {response.attribution_token}")
# [END discoveryengine_v1beta_recommendationservice_recommend]