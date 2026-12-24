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

// [START contactcenterinsights_v1_contactcenterinsights_qaquestion_update]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Updates a QA question.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region/location ID (for example, 'us-central1').
 * @param {string} qaScorecardId - The ID of the parent QA scorecard.
 * @param {string} revisionId - The ID of the parent scorecard revision. Must be in EDITABLE state.
 * @param {string} qaQuestionId - The ID of the QA question to update.
 */
async function updateQaQuestion(projectId, locationId, qaScorecardId, revisionId, qaQuestionId) {
  try {
    const updateMask = {
      paths: ['abbreviation'],
    };
    const qaQuestion = {
      name: `projects/${projectId}/locations/${locationId}/qaScorecards/${qaScorecardId}/revisions/${revisionId}/qaQuestions/${qaQuestionId}`,
      abbreviation: 'Updated abbreviation',
    };

    const [response] = await client.updateQaQuestion({
      qaQuestion,
      updateMask,
    });

    console.log(`Updated QA question: ${response.name}`);
    console.log(`Abbreviation: ${response.abbreviation}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: QA question not found (project=${projectId}, location=${locationId}, qaScorecard=${qaScorecardId}, revision=${revisionId}, qaQuestion=${qaQuestionId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Scorecard revision is not in an editable state (project=${projectId}, location=${locationId}, qaScorecard=${qaScorecardId}, revision=${revisionId}, qaQuestion=${qaQuestionId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update QA question (project=${projectId}, location=${locationId}, qaScorecard=${qaScorecardId}, revision=${revisionId}, qaQuestion=${qaQuestionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateQaQuestion };
// [END contactcenterinsights_v1_contactcenterinsights_qaquestion_update]