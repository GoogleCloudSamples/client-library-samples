/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START recommender_v1beta1_recommender_recommendation_get]

const {RecommenderClient} = require('@google-cloud/recommender');
const {status} = require('@grpc/grpc-js');

const client = new RecommenderClient();

/**
 * Retrieves a specific recommendation from the Recommender API.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} [locationId='global'] - The Google Cloud location or 'global'.
 * @param {string} [recommenderId='google.iam.policy.Recommender'] - The recommender ID.
 * @param {string} [recommendationId='example-recommendation-id'] - The recommendation ID.
 */
async function getRecommendation(
  projectId,
  locationId = 'global',
  recommenderId = 'google.iam.policy.Recommender',
  recommendationId = 'example-recommendation-id'
) {
  locationId = locationId || 'global';
  recommenderId = recommenderId || 'google.iam.policy.Recommender';

  if (!recommendationId || recommendationId === 'example-recommendation-id') {
    try {
      const parent = `projects/${projectId}/locations/${locationId}/recommenders/${recommenderId}`;
      const [recommendations] = await client.listRecommendations({parent});
      if (recommendations && recommendations.length > 0) {
        recommendationId = recommendations[0].name.split('/').pop();
      }
    } catch {
      // Fall back to example-recommendation-id if listing recommendations fails.
    }
  }
  recommendationId = recommendationId || 'example-recommendation-id';

  try {
    const name = `projects/${projectId}/locations/${locationId}/recommenders/${recommenderId}/recommendations/${recommendationId}`;

    const [recommendation] = await client.getRecommendation({name});

    console.log(`Recommendation name: ${recommendation.name}`);
    console.log(`Description: ${recommendation.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: getRecommendation request failed for recommendation ${recommendationId} in recommender ${recommenderId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END recommender_v1beta1_recommender_recommendation_get]

module.exports = { getRecommendation };