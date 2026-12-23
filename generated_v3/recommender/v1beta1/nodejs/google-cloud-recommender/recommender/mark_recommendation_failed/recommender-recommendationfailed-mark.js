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

// [START recommender_v1beta1_recommender_mark_recommendation_failed]

const {RecommenderClient} = require('@google-cloud/recommender');
const {status} = require('@grpc/grpc-js');

const client = new RecommenderClient();

/**
 * Marks a recommendation as failed.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the recommendation, such as 'global' or a specific region.
 * @param {string} recommenderId - The recommender identifier.
 * @param {string} recommendationId - The server-generated recommendation ID.
 * @param {string} etag - The fingerprint of the recommendation to mark as failed.
 */
async function markRecommendationFailed(projectId, locationId, recommenderId, recommendationId, etag) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/recommenders/${recommenderId}/recommendations/${recommendationId}`;
    const formattedEtag = etag.startsWith('"') && etag.endsWith('"') ? etag : `"${etag}"`;

    const request = {
      name,
      etag: formattedEtag,
    };

    const [recommendation] = await client.markRecommendationFailed(request);

    console.log(`Recommendation name: ${recommendation.name}`);
    console.log(`Updated recommendation state: ${recommendation.stateInfo?.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Error: Verify that the recommendation is in an eligible state and the etag is current: ${err.message}`);
    } else {
      console.error(`Error: markRecommendationFailed request failed for recommendation ${recommendationId} in recommender ${recommenderId}, location ${locationId}, project ${projectId}: ${err.message}`);
    }
  }
}

// [END recommender_v1beta1_recommender_mark_recommendation_failed]

module.exports = { markRecommendationFailed };