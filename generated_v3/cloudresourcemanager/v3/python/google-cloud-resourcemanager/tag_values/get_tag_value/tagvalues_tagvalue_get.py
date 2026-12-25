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

# [START cloudresourcemanager_v3_tagvalues_tagvalue_get]
import sys

import google.api_core.exceptions
from google.cloud import resourcemanager_v3

client = resourcemanager_v3.TagValuesClient()


def get_tag_value(tag_value_id: str) -> None:
    """Retrieves a TagValue resource by its server-generated identifier.

    Args:
        tag_value_id: The server-generated identifier of the TagValue.
    """
    name = f"tagValues/{tag_value_id}"

    try:
        response = client.get_tag_value(name=name)
        print(f"Retrieved TagValue: {response.name}")
        print(f"Short name: {response.short_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetTagValue request failed for tag value {tag_value_id}: {e}",
            file=sys.stderr,
        )
# [END cloudresourcemanager_v3_tagvalues_tagvalue_get]