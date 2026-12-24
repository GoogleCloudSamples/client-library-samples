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

// [START contactcenterinsights_v1_contactcenterinsights_feedbacklabel_get]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');

/**
 * Retrieves a specific feedback label from a conversation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID (for example, 'us-central1').
 * @param {string} conversationId - The identifier of the parent conversation.
 * @param {string} feedbackLabelId - The identifier of the feedback label to retrieve.
 */
async function getFeedbackLabel(projectId, locationId, conversationId, feedbackLabelId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-contactcenterinsights.googleapis.com`}
      : {};
  const client = new ContactCenterInsightsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/conversations/${conversationId}/feedbackLabels/${feedbackLabelId}`;

    const request = {
      name,
    };

    const [feedbackLabel] = await client.getFeedbackLabel(request);

    console.log(`Feedback Label Name: ${feedbackLabel.name}`);
    if (feedbackLabel.createTime && feedbackLabel.createTime.seconds !== undefined) {
      console.log(`Creation Date: ${new Date(Number(feedbackLabel.createTime.seconds) * 1000).toISOString()}`);
    }
    if (feedbackLabel.label) {
      console.log(`Label: ${feedbackLabel.label}`);
    }
    if (feedbackLabel.labeledResource) {
      console.log(`Labeled Resource: ${feedbackLabel.labeledResource}`);
    }
    if (feedbackLabel.qaAnswerLabel && feedbackLabel.qaAnswerLabel.key) {
      console.log(`QA Answer Key: ${feedbackLabel.qaAnswerLabel.key}`);
    }
  } catch (err) {
    console.error(
      `error: failed to get feedback label (projectId=${projectId}, locationId=${locationId}, conversationId=${conversationId}, feedbackLabelId=${feedbackLabelId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getFeedbackLabel };
// [END contactcenterinsights_v1_contactcenterinsights_feedbacklabel_get]