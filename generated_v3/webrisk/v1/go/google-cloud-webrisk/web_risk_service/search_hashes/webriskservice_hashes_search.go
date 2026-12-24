// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START webrisk_v1_webriskservice_hashes_search]

import (
	"context"
	"fmt"
	"io"

	webrisk "cloud.google.com/go/webrisk/apiv1"
	webriskpb "cloud.google.com/go/webrisk/apiv1/webriskpb"
)

// searchHashes searches for threat matches matching the provided hash prefix.
func searchHashes(ctx context.Context, w io.Writer, hashPrefix string) error {
	threatTypes := []webriskpb.ThreatType{
		webriskpb.ThreatType_MALWARE,
		webriskpb.ThreatType_SOCIAL_ENGINEERING,
	}

	client, err := webrisk.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &webriskpb.SearchHashesRequest{
		HashPrefix:  []byte(hashPrefix),
		ThreatTypes: threatTypes,
	}

	resp, err := client.SearchHashes(ctx, req)
	if err != nil {
		return fmt.Errorf("searching hashes for prefix %q: %w", hashPrefix, err)
	}

	for _, threat := range resp.GetThreats() {
		fmt.Fprintf(w, "Threat type: %v\n", threat.GetThreatTypes())
		fmt.Fprintf(w, "Hash: %x\n", threat.GetHash())
		fmt.Fprintf(w, "Expire time: %v\n", threat.GetExpireTime().AsTime())
	}

	if len(resp.GetThreats()) == 0 {
		fmt.Fprintln(w, "No threats found for the given hash prefix.")
	}

	return nil
}

// [END webrisk_v1_webriskservice_hashes_search]