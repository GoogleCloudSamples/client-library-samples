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

// [START contactcenterinsights_v1_contactcenterinsights_feedbacklabel_delete]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');

const client = new ContactCenterInsightsClient();

/**
 * Deletes a feedback label from a conversation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} conversationId - The ID of the parent conversation.
 * @param {string} feedbackLabelId - The ID of the feedback label to delete.
 */
async function deleteFeedbackLabel(projectId, locationId, conversationId, feedbackLabelId) {
  try {
    const name = client.projectLocationConversationFeedbackLabelsPath(
      projectId,
      locationId,
      conversationId,
      feedbackLabelId
    );

    const request = {
      name,
    };

    await client.deleteFeedbackLabel(request);
    console.log(`Deleted feedback label: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete feedback label (project=${projectId}, location=${locationId}, conversation=${conversationId}, feedback_label=${feedbackLabelId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteFeedbackLabel };
// [END contactcenterinsights_v1_contactcenterinsights_feedbacklabel_delete]