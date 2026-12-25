# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START retail_v2alpha_projectservice_loggingconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.ProjectServiceClient()


def get_logging_config(project_id: str) -> None:
    """Use the get_logging_config method

    Args:
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/loggingConfig"

    request = retail_v2alpha.GetLoggingConfigRequest(name=name)

    try:
        response = client.get_logging_config(request=request)
        print(f"Retrieved logging config: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetLoggingConfig request failed for logging config in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_projectservice_loggingconfig_get]