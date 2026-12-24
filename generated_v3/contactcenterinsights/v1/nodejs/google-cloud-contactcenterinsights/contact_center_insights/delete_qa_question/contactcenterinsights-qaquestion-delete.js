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

// [START contactcenterinsights_v1_contactcenterinsights_qaquestion_delete]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');

const client = new ContactCenterInsightsClient();

/**
 * Deletes a QA question from a QA scorecard revision.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the Contact Center Insights QA question.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1') hosting the QA scorecard and question.
 * @param {string} qaScorecardId - The ID of the parent QA scorecard.
 * @param {string} revisionId - The ID of the QA scorecard revision containing the QA question.
 * @param {string} qaQuestionId - The ID of the QA question to delete.
 */
async function deleteQaQuestion(projectId, locationId, qaScorecardId, revisionId, qaQuestionId) {
  try {
    // Construct the fully-qualified QA question resource name.
    const name = `projects/${projectId}/locations/${locationId}/qaScorecards/${qaScorecardId}/revisions/${revisionId}/qaQuestions/${qaQuestionId}`;

    const request = {
      name,
    };

    await client.deleteQaQuestion(request);
    console.log(`Deleted QA question: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete QA question (projectId=${projectId}, locationId=${locationId}, qaScorecardId=${qaScorecardId}, revisionId=${revisionId}, qaQuestionId=${qaQuestionId}, code=${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteQaQuestion };
// [END contactcenterinsights_v1_contactcenterinsights_qaquestion_delete]