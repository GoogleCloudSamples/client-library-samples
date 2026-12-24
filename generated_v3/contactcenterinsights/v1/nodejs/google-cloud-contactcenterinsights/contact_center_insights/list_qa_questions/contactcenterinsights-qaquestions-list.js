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

// [START contactcenterinsights_v1_contactcenterinsights_qaquestions_list]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Lists QA questions for a QA scorecard revision.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 * @param {string} qaScorecardId - The ID of the QA scorecard.
 * @param {string} revisionId - The revision ID of the QA scorecard (for example, 'latest').
 */
async function listQaQuestions(projectId, locationId, qaScorecardId, revisionId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/qaScorecards/${qaScorecardId}/revisions/${revisionId}`;
    const request = {
      parent,
    };

    const [questions] = await client.listQaQuestions(request);

    for (const question of questions) {
      console.log(`Resource ID: ${question.name}`);
      if (question.createTime) {
        console.log(`Create Time: ${question.createTime.seconds}`);
      }
      console.log(`Abbreviation: ${question.abbreviation}`);
      console.log(`Order: ${question.order}`);
      console.log(`Question Body: ${question.questionBody}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, qaScorecardId=${qaScorecardId}, revisionId=${revisionId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, qaScorecardId=${qaScorecardId}, revisionId=${revisionId}): ${err.message}`);
    } else {
      console.error(`error: request failed with status ${err.code} (projectId=${projectId}, locationId=${locationId}, qaScorecardId=${qaScorecardId}, revisionId=${revisionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listQaQuestions };
// [END contactcenterinsights_v1_contactcenterinsights_qaquestions_list]