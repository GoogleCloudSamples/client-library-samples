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

// [START contactcenterinsights_v1_contactcenterinsights_qaquestion_get]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Retrieves a QA question from an existing scorecard revision.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID (for example, 'us-central1').
 * @param {string} qaScorecardId - The ID of the QA scorecard.
 * @param {string} revisionId - The ID or alternate ID (for example, 'latest') of the scorecard revision.
 * @param {string} qaQuestionId - The ID of the QA question to retrieve.
 */
async function getQaQuestion(projectId, locationId, qaScorecardId, revisionId, qaQuestionId) {
  const name = `projects/${projectId}/locations/${locationId}/qaScorecards/${qaScorecardId}/revisions/${revisionId}/qaQuestions/${qaQuestionId}`;

  try {
    const [qaQuestion] = await client.getQaQuestion({name});

    console.log(`Resource ID: ${qaQuestion.name}`);
    if (qaQuestion.createTime) {
      console.log(`Creation Date: ${qaQuestion.createTime.seconds || qaQuestion.createTime}`);
    }
    console.log(`Question Body: ${qaQuestion.questionBody}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: QA question not found (project=${projectId}, location=${locationId}, scorecard=${qaScorecardId}, revision=${revisionId}, question=${qaQuestionId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for QA question (project=${projectId}, location=${locationId}, scorecard=${qaScorecardId}, revision=${revisionId}, question=${qaQuestionId}): ${err.message}`);
    } else {
      console.error(`error: Failed to get QA question (project=${projectId}, location=${locationId}, scorecard=${qaScorecardId}, revision=${revisionId}, question=${qaQuestionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getQaQuestion };
// [END contactcenterinsights_v1_contactcenterinsights_qaquestion_get]