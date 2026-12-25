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

# [START recommender_v1_recommender_mark_recommendation_succeeded]
import sys

import google.api_core.exceptions
from google.cloud import recommender_v1

client = recommender_v1.RecommenderClient()


def mark_recommendation_succeeded(
    project_id: str,
    location_id: str,
    recommender_id: str,
    recommendation_id: str,
) -> None:
    """Marks a recommendation state as succeeded.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region for the recommendation, such as 'global'.
        recommender_id: The recommender identifier.
        recommendation_id: The server-generated ID of the recommendation to mark as succeeded. Read this identifier from the response of a ListRecommendations or GetRecommendation call.
    """
    name = client.recommendation_path(
        project_id, location_id, recommender_id, recommendation_id
    )
    state_metadata = {"applied_by": "example-user"}

    try:
        recommendation = client.get_recommendation(name=name)
        etag = recommendation.etag

        response = client.mark_recommendation_succeeded(
            name=name,
            state_metadata=state_metadata,
            etag=etag,
        )
        print(f"Marked recommendation as succeeded: {response.name}")
        print(f"State: {response.state_info.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the recommendation exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            f"Error: Verify that the recommendation etag matches and the state is valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: MarkRecommendationSucceeded request failed for recommendation {recommendation_id} in recommender {recommender_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END recommender_v1_recommender_mark_recommendation_succeeded]