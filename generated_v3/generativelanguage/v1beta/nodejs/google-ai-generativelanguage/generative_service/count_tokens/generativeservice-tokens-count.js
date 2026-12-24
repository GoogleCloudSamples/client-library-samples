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

// [START generativelanguage_v1beta_generativeservice_count_tokens]

const {GenerativeServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new GenerativeServiceClient();

/**
 * Use the countTokens method
 *
 * @param {string} modelId - The identifier of the Model to use for token counting, such as an existing model obtained from the ListModels method (for example, 'gemini-2.0-flash').
 */
async function countTokens(modelId) {
  try {
    const model = `models/${modelId}`;
    const contents = [
      {
        role: 'user',
        parts: [{text: 'Explain the mechanism of photosynthesis'}],
      },
    ];

    const [response] = await client.countTokens({
      model,
      contents,
    });

    console.log(`Total tokens: ${response.totalTokens}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the model exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: CountTokens request failed for model ${modelId}: ${err.message}`
    );
  }
}

// [END generativelanguage_v1beta_generativeservice_count_tokens]

module.exports = { countTokens };