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

// [START language_v1beta2_languageservice_moderate_text]

const {LanguageServiceClient} = require('@google-cloud/language');
const {status} = require('@grpc/grpc-js');

const client = new LanguageServiceClient();

/**
 * Moderates text content for sensitive categories using the Language service.
 */
async function moderateText() {
  try {
    const document = {
      content: 'Example text to be evaluated for sensitive or harmful content.',
      type: 'PLAIN_TEXT',
    };

    const [response] = await client.moderateText({document});

    for (const category of response.moderationCategories || []) {
      console.log(
        `Category: ${category.name}, Confidence: ${category.confidence}`
      );
    }
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the document content is valid and supported: ${err.message}`
      );
    } else {
      console.error(`Error: ModerateText request failed: ${err.message}`);
    }
  }
}

// [END language_v1beta2_languageservice_moderate_text]

module.exports = { moderateText };