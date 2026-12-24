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

# [START contactcenterinsights_v1_contactcenterinsights_phrasematcher_create]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1


def create_phrase_matcher(project_id: str, location_id: str) -> None:
    """Creates a phrase matcher in Google Cloud Contact Center Insights.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us-central1').
    """
    client = contact_center_insights_v1.ContactCenterInsightsClient()
    parent = client.common_location_path(project_id, location_id)

    rule = contact_center_insights_v1.PhraseMatchRule(
        query="hello world",
        config=contact_center_insights_v1.PhraseMatchRuleConfig(
            exact_match_config=contact_center_insights_v1.ExactMatchConfig(
                case_sensitive=False,
            ),
        ),
    )
    rule_group = contact_center_insights_v1.PhraseMatchRuleGroup(
        type_=contact_center_insights_v1.PhraseMatchRuleGroup.PhraseMatchRuleGroupType.ALL_OF,
        phrase_match_rules=[rule],
    )
    phrase_matcher = contact_center_insights_v1.PhraseMatcher(
        display_name="example-phrase-matcher",
        type_=contact_center_insights_v1.PhraseMatcher.PhraseMatcherType.ANY_OF,
        active=True,
        phrase_match_rule_groups=[rule_group],
    )

    try:
        response = client.create_phrase_matcher(
            parent=parent,
            phrase_matcher=phrase_matcher,
        )
        print(f"Created phrase matcher: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to create phrase matcher in project={project_id} location={location_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_phrasematcher_create]